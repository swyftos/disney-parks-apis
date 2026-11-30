package com.disney.wdpro.mstemplate.ui.cutsame;

import android.graphics.PointF;
import com.disney.wdpro.mstemplate.bean.template.MeicamNvsTemplateFootageCorrespondingClipInfo;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J(\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/cutsame/CutSameEditorListener;", "", "finish", "", "reConnectTimelineWithLiveWindow", "getVideoData", "templateClipList", "", "Lcom/disney/wdpro/mstemplate/bean/template/MeicamNvsTemplateFootageCorrespondingClipInfo;", "needSeekPosition", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "pointFList", "Landroid/graphics/PointF;", "scaleValue", "", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CutSameEditorListener {
    void finish();

    void getVideoData(List<MeicamNvsTemplateFootageCorrespondingClipInfo> templateClipList);

    void needSeekPosition(long position, List<PointF> pointFList, float scaleValue);

    void reConnectTimelineWithLiveWindow();
}
