package com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.navigation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.HawkeyePhotoPassPopupModalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/a;", "Lh/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult;", "<init>", "()V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;)Landroid/content/Intent;", "", "resultCode", "intent", "b", "(ILandroid/content/Intent;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends h.a<HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams, PhotoPassPopupUnlinkMBPResult> {
    public static final int $stable = 8;

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Intent createIntent(@NotNull Context context, @NotNull HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intentAddFlags = HawkeyePhotoPassPopupModalActivity.INSTANCE.a(context, input).addFlags(67108864).addFlags(536870912);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        return intentAddFlags;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassPopupUnlinkMBPResult parseResult(int resultCode, @Nullable Intent intent) {
        Bundle extras;
        if (resultCode == -1) {
            String string = null;
            if (intent != null && (extras = intent.getExtras()) != null) {
                string = extras.getString(HawkeyePhotoPassPopupModalActivity.PHOTO_PASS_POPUP_RESULT_KEY, null);
            }
            if (string != null) {
                return new PhotoPassPopupUnlinkMBPResult.UnlinkMBPSuccess(string);
            }
        }
        return PhotoPassPopupUnlinkMBPResult.UnlinkMBPFailure.INSTANCE;
    }
}
