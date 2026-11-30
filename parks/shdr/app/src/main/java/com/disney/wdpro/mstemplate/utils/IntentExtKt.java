package com.disney.wdpro.mstemplate.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.mstemplate.bean.Template;
import com.disney.wdpro.mstemplate.manager.VideoTemplateManager;
import com.disney.wdpro.mstemplate.ui.cutsame.CoverEditActivity;
import com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity;
import com.disney.wdpro.mstemplate.ui.media.MaterialSelectActivity;
import com.disney.wdpro.mstemplate.ui.player.MediaPreviewActivity;
import com.mobile.auth.gatewayauth.Constant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u001a7\u0010\t\u001a\u00020\b*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000f\u001a\u00020\b*\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0012\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroid/app/Activity;", "", "mTemplateId", "Lcom/disney/wdpro/mstemplate/bean/Template;", "mTemplate", "", "Lcom/disney/wdpro/mstemplate/bean/TemplateClip;", "mClipList", "", "startMaterialSelect", "(Landroid/app/Activity;Ljava/lang/String;Lcom/disney/wdpro/mstemplate/bean/Template;Ljava/util/List;)V", "Landroid/content/Context;", "previewUrl", "", "mediaType", "startMediaPreview", "(Landroid/content/Context;Ljava/lang/String;I)V", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "startCoverEdit", "(Landroid/app/Activity;ILjava/lang/String;)V", "startCutCompile", "(Landroid/app/Activity;Ljava/lang/String;)V", "msTemplate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class IntentExtKt {
    public static final void startCoverEdit(Activity activity, int i, String str) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Bundle bundle = new Bundle();
        bundle.putString(com.disney.wdpro.mstemplate.common.Constant.TEMPLATE_ID, str);
        VideoTemplateManager.INSTANCE.jumpActivityForResult(activity, CoverEditActivity.class, bundle, true, i);
    }

    public static final void startCutCompile(Activity activity, String mTemplateId) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(mTemplateId, "mTemplateId");
        Bundle bundle = new Bundle();
        bundle.putString(com.disney.wdpro.mstemplate.common.Constant.TEMPLATE_ID, mTemplateId);
        VideoTemplateManager.INSTANCE.jumpActivity(activity, CutCompileActivity.class, bundle);
    }

    public static final void startMaterialSelect(Activity activity, String str, Template template, List list) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (str == null || template == null || list == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MaterialSelectActivity.class);
        intent.putExtra(com.disney.wdpro.mstemplate.common.Constant.TEMPLATE_ID, str);
        intent.putExtra("template", template);
        Bundle bundle = new Bundle();
        intent.putParcelableArrayListExtra(com.disney.wdpro.mstemplate.common.Constant.TEMPLATE_CLIP_LIST, (ArrayList) list);
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }

    public static final void startMediaPreview(Context context, String str, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) MediaPreviewActivity.class);
        intent.putExtra("previewUrl", str);
        intent.putExtra(com.disney.wdpro.mstemplate.common.Constant.MEDIA_TYPE, i);
        context.startActivity(intent);
    }
}
