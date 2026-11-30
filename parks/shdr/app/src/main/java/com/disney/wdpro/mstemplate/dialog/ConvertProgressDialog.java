package com.disney.wdpro.mstemplate.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.databinding.DialogConvertProgressBinding;
import com.disney.wdpro.mstemplate.di.VideoTemplateComponentProvider;
import com.disney.wdpro.mstemplate.engine.observer.ConvertFileObserver;
import com.disney.wdpro.mstemplate.engine.util.ConvertFileManager;
import com.disney.wdpro.mstemplate.engine.util.IConvertManager;
import com.disney.wdpro.mstemplate.engine.util.PathUtils;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.mstemplate.utils.FileExt;
import com.disney.wdpro.mstemplate.utils.ThreadUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.meicam.sdk.NvsMediaFileConvertor;
import java.io.File;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/disney/wdpro/mstemplate/dialog/ConvertProgressDialog;", "Landroid/app/Dialog;", "Landroid/content/Context;", "context", "", "themeResId", "Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam;", "convertParam", "Lcom/disney/wdpro/mstemplate/engine/util/ConvertFileManager$EventListener;", "listener", "<init>", "(Landroid/content/Context;ILcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam;Lcom/disney/wdpro/mstemplate/engine/util/ConvertFileManager$EventListener;)V", "", "initData", "()V", "initListener", "initView", NotificationCompat.CATEGORY_PROGRESS, "updateProgress", "(I)V", "Lcom/disney/wdpro/mstemplate/engine/observer/ConvertFileObserver;", "observer", "registerConvertFileObserver", "(Lcom/disney/wdpro/mstemplate/engine/observer/ConvertFileObserver;)V", "unregisterConvertFileObserver", "", "convertFiles", "(Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam;", "Lcom/disney/wdpro/mstemplate/engine/util/ConvertFileManager$EventListener;", "Lcom/disney/wdpro/support/acp/ACPUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "mConvertFileObserver", "Lcom/disney/wdpro/mstemplate/engine/observer/ConvertFileObserver;", "Lcom/disney/wdpro/mstemplate/databinding/DialogConvertProgressBinding;", "binding$delegate", "Lkotlin/Lazy;", "getBinding", "()Lcom/disney/wdpro/mstemplate/databinding/DialogConvertProgressBinding;", "binding", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConvertProgressDialog extends Dialog {

    @Inject
    public ACPUtils acpUtils;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final Lazy binding;
    private final Context context;
    private final IConvertManager.ConvertParam convertParam;
    private final ConvertFileManager.EventListener listener;
    private ConvertFileObserver mConvertFileObserver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvertProgressDialog(Context context, int i, IConvertManager.ConvertParam convertParam, ConvertFileManager.EventListener listener) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(convertParam, "convertParam");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.context = context;
        this.convertParam = convertParam;
        this.listener = listener;
        this.binding = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.dialog.ConvertProgressDialog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ConvertProgressDialog.binding_delegate$lambda$0(this.f$0);
            }
        });
    }

    public /* synthetic */ ConvertProgressDialog(Context context, int i, IConvertManager.ConvertParam convertParam, ConvertFileManager.EventListener eventListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? R.style.dialog_DimEnabled : i, convertParam, eventListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogConvertProgressBinding binding_delegate$lambda$0(ConvertProgressDialog convertProgressDialog) {
        DialogConvertProgressBinding dialogConvertProgressBindingInflate = DialogConvertProgressBinding.inflate(convertProgressDialog.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(dialogConvertProgressBindingInflate, "inflate(...)");
        return dialogConvertProgressBindingInflate;
    }

    private final boolean convertFiles(IConvertManager.ConvertParam convertParam) {
        if (convertParam == null) {
            return false;
        }
        final Map<String, IConvertManager.ConvertParam.Param> map = convertParam.paramMap;
        if (map.isEmpty()) {
            return false;
        }
        ThreadUtils.getIoPool().execute(new Runnable() { // from class: com.disney.wdpro.mstemplate.dialog.ConvertProgressDialog$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ConvertProgressDialog.convertFiles$lambda$6(map, this);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convertFiles$lambda$6(Map map, final ConvertProgressDialog convertProgressDialog) {
        String videoConvertDir = PathUtils.INSTANCE.getVideoConvertDir();
        Set setEntrySet = map.entrySet();
        final IConvertManager.ConvertParam convertParam = new IConvertManager.ConvertParam();
        final IConvertManager.ConvertParam convertParam2 = new IConvertManager.ConvertParam();
        Iterator it = setEntrySet.iterator();
        final boolean z = false;
        while (it.hasNext()) {
            IConvertManager.ConvertParam.Param param = (IConvertManager.ConvertParam.Param) ((Map.Entry) it.next()).getValue();
            String destFilePath = ConvertFileManager.getDestFilePath(param.srcFile, videoConvertDir);
            Hashtable<String, Object> configurations = param.getConfigurations();
            Object obj = configurations != null ? configurations.get(NvsMediaFileConvertor.CONVERTOR_NO_VIDEO) : null;
            boolean z2 = obj instanceof Boolean ? !((Boolean) obj).booleanValue() : true;
            String str = z2 ? ".mp4" : ".mp3";
            String str2 = destFilePath + str;
            param.dstFile = str2;
            if (z2 && ((configurations == null || !configurations.contains(NvsMediaFileConvertor.CONVERTOR_CUSTOM_VIDEO_HEIGHT)) && configurations != null)) {
                configurations.put(NvsMediaFileConvertor.CONVERTOR_CUSTOM_VIDEO_HEIGHT, 1080);
            }
            param.setConfigurations(configurations);
            if (new File(str2).exists()) {
                convertParam2.appendParam(param);
            } else {
                File file = new File(destFilePath);
                if (file.exists()) {
                    if (z2) {
                        FileExt.rename(file, file.getName() + str);
                    }
                    convertParam2.appendParam(param);
                } else {
                    convertParam.appendParam(param);
                    z = true;
                }
            }
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.dialog.ConvertProgressDialog$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                ConvertProgressDialog.convertFiles$lambda$6$lambda$5(z, convertParam, convertProgressDialog, convertParam2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convertFiles$lambda$6$lambda$5(boolean z, IConvertManager.ConvertParam convertParam, ConvertProgressDialog convertProgressDialog, IConvertManager.ConvertParam convertParam2) {
        if (z) {
            ConvertFileManager.getInstance().convertFile(convertParam);
        } else {
            convertProgressDialog.listener.onConvertFinish(convertParam2, true);
            convertProgressDialog.dismiss();
        }
    }

    private final DialogConvertProgressBinding getBinding() {
        return (DialogConvertProgressBinding) this.binding.getValue();
    }

    private final void initData() {
        convertFiles(this.convertParam);
        getBinding().dialogTitleNotice.setText(this.context.getString(R.string.dialog_notice));
    }

    private final void initListener() {
        ConvertFileObserver convertFileObserver = new ConvertFileObserver() { // from class: com.disney.wdpro.mstemplate.dialog.ConvertProgressDialog.initListener.1
            @Override // com.disney.wdpro.mstemplate.engine.observer.ConvertFileObserver
            public void onConvertCancel() {
                ConvertProgressDialog.this.listener.onConvertCancel();
                ConvertProgressDialog.this.dismiss();
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.ConvertFileObserver
            public void onConvertFinish(IConvertManager.ConvertParam convertParam, boolean convertSuccess) {
                super.onConvertFinish(convertParam, convertSuccess);
                ConvertProgressDialog.this.updateProgress(100);
                ConvertProgressDialog.this.listener.onConvertFinish(convertParam, convertSuccess);
                ConvertProgressDialog.this.dismiss();
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.ConvertFileObserver
            public void onConvertProgress(float progress) {
                ConvertProgressDialog.this.updateProgress((int) progress);
            }
        };
        this.mConvertFileObserver = convertFileObserver;
        registerConvertFileObserver(convertFileObserver);
    }

    private final void initView() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        updateProgress(0);
        ExtendedKt.clickWithTrigger$default(getBinding().dialogTextCancel, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.dialog.ConvertProgressDialog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConvertProgressDialog.initView$lambda$3((AppCompatTextView) obj);
            }
        }, 1, null);
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.mstemplate.dialog.ConvertProgressDialog$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ConvertProgressDialog.initView$lambda$4(this.f$0, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3(AppCompatTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtils.cancel(ThreadUtils.getIoPool());
        ConvertFileManager.getInstance().cancelConvert();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(ConvertProgressDialog convertProgressDialog, DialogInterface dialogInterface) {
        convertProgressDialog.unregisterConvertFileObserver(convertProgressDialog.mConvertFileObserver);
    }

    private final void registerConvertFileObserver(ConvertFileObserver observer) {
        if (observer != null) {
            ConvertFileManager.getInstance().registerConvertFileObserver(observer);
        }
    }

    private final void unregisterConvertFileObserver(ConvertFileObserver observer) {
        if (observer != null) {
            ConvertFileManager.getInstance().unregisterConvertFileObserver(observer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateProgress(int progress) {
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ComponentCallbacks2 application = ((Activity) context).getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.mstemplate.di.VideoTemplateComponentProvider");
        ((VideoTemplateComponentProvider) application).getVideoTemplateComponent().inject(this);
        setContentView(getBinding().getRoot());
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        initView();
        initListener();
        initData();
    }
}
