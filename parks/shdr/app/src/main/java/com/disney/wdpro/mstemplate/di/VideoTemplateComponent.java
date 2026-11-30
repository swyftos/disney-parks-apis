package com.disney.wdpro.mstemplate.di;

import com.disney.wdpro.mstemplate.dialog.ConvertProgressDialog;
import com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog;
import com.disney.wdpro.mstemplate.ui.cutsame.CoverEditActivity;
import com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity;
import com.disney.wdpro.mstemplate.ui.cutsame.CutSameEditorActivity;
import com.disney.wdpro.mstemplate.ui.cutsame.TailorActivity;
import com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity;
import com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity;
import com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\nH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\rH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u000eH&¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mstemplate/di/VideoTemplateComponent;", "", "inject", "", ActionFloatingViewItem.a, "Lcom/disney/wdpro/mstemplate/ui/template/TemplatePreviewActivity;", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CutSameEditorActivity;", "Lcom/disney/wdpro/mstemplate/ui/media/MaterialSelectActivity;", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CoverEditActivity;", "Lcom/disney/wdpro/mstemplate/ui/cutsame/TailorActivity;", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CutCompileActivity;", "dialog", "Lcom/disney/wdpro/mstemplate/dialog/PrivacyPolicyDialog;", "Lcom/disney/wdpro/mstemplate/dialog/ConvertProgressDialog;", "Lcom/disney/wdpro/mstemplate/view/TrafficControlAlertDialog;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface VideoTemplateComponent {
    void inject(ConvertProgressDialog dialog);

    void inject(PrivacyPolicyDialog dialog);

    void inject(CoverEditActivity activity);

    void inject(CutCompileActivity activity);

    void inject(CutSameEditorActivity activity);

    void inject(TailorActivity activity);

    void inject(MaterialSelectActivity activity);

    void inject(TemplatePreviewActivity activity);

    void inject(TrafficControlAlertDialog dialog);
}
