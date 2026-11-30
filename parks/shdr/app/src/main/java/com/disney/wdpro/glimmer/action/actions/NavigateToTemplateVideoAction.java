package com.disney.wdpro.glimmer.action.actions;

import com.disney.wdpro.glimmer.action.GlimmerAction;
import com.disney.wdpro.glimmer.action.listener.GlimmerListener;
import com.disney.wdpro.glimmer.action.model.TemplateModel;
import com.disney.wdpro.mstemplate.bean.Template;
import com.disney.wdpro.mstemplate.bean.UserInfo;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class NavigateToTemplateVideoAction implements GlimmerAction {
    @Override // com.disney.wdpro.glimmer.action.GlimmerAction
    public void onAction(String str, GlimmerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TemplateModel templateModel = (TemplateModel) new Gson().fromJson(str, TemplateModel.class);
        Template template = new Template(null, null, null, null, null, null, null, null, null, 0L, 0, 0, 0, 0, 0, null, 0, null, 0.0f, 0, null, false, false, null, false, null, null, 134217727, null);
        template.setId(templateModel.getId());
        template.setDisplayName(templateModel.getName());
        template.setDescription(templateModel.getDesc());
        template.setDescriptionZhCn(templateModel.getDesc());
        template.setCoverUrl(templateModel.getCoverFile());
        template.setPreviewVideoUrl(templateModel.getGiftFile());
        template.setPackageUrl(templateModel.getTempFile());
        template.setDuration(templateModel.getVideoLength());
        template.setShotsNumber(6);
        template.setDefaultAspectRatio(4);
        template.setUserInfo(new UserInfo(templateModel.getName(), null, 2, null));
        String endTime = templateModel.getEndTime();
        if (endTime == null) {
            endTime = "";
        }
        template.setCreateTime(endTime);
        template.setShowBindStatus(templateModel.getBindStatus());
        template.setSdcardTemplate(false);
        String tag = templateModel.getTag();
        template.setShowLimitTag(!(tag == null || tag.length() == 0));
        template.setLimitTagContent(templateModel.getTag());
        template.setUnlocked(templateModel.getUnlocked());
        template.setPackageName(templateModel.getPackageName());
        template.setPackageImage(templateModel.getPackageImage());
        listener.navigateToVideoTemplate(template);
    }
}
