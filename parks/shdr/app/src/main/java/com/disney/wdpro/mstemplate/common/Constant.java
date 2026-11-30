package com.disney.wdpro.mstemplate.common;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/mstemplate/common/Constant;", "", "<init>", "()V", "DATA_TEMPLATE", "", "TEMPLATE_ID", "TEMPLATE_RATIO", "TEMPLATE_CLIP_LIST", "TEMPLATE_CLIP", "TEMPLATE_OPEN_GIFT", "SELECTED_TYPE", "MEDIA_TYPE", "TYPE_ALL", "", "TYPE_VIDEO", "TYPE_PHOTO", "TRACK_INDEX_MAIN", "NEED_100_SPEED", "", "EnableRawFilterMaskRender", "TYPE_AI_CAPTION", "REQUEST_CODE_1", "TEMPLATE_NEED_EDIT", "REQUEST_SELECT_IMAGE_COVER_CODE", "templateName", "getTemplateName", "()Ljava/lang/String;", "setTemplateName", "(Ljava/lang/String;)V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Constant {
    public static final String DATA_TEMPLATE = "template";
    public static final boolean EnableRawFilterMaskRender = true;
    public static final Constant INSTANCE = new Constant();
    public static final String MEDIA_TYPE = "media.type";
    public static final boolean NEED_100_SPEED = true;
    public static final int REQUEST_CODE_1 = 1;
    public static final int REQUEST_SELECT_IMAGE_COVER_CODE = 107;
    public static final String SELECTED_TYPE = "selected.type";
    public static final String TEMPLATE_CLIP = "template.clip";
    public static final String TEMPLATE_CLIP_LIST = "template.clip.list";
    public static final String TEMPLATE_ID = "template.id";
    public static final String TEMPLATE_NEED_EDIT = "template.needEdit";
    public static final String TEMPLATE_OPEN_GIFT = "template.open.gift";
    public static final String TEMPLATE_RATIO = "template.ratio";
    public static final int TRACK_INDEX_MAIN = 0;
    public static final int TYPE_AI_CAPTION = 1;
    public static final int TYPE_ALL = 0;
    public static final int TYPE_PHOTO = 2;
    public static final int TYPE_VIDEO = 1;
    private static String templateName;

    private Constant() {
    }

    public final String getTemplateName() {
        return templateName;
    }

    public final void setTemplateName(String str) {
        templateName = str;
    }
}
